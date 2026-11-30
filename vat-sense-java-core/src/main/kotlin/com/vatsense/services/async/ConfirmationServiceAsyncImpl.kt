// Confirmations: the signed record behind a confirmation number (December 2026).

package com.vatsense.services.async

import com.vatsense.core.ClientOptions
import com.vatsense.core.RequestOptions
import com.vatsense.core.handlers.errorBodyHandler
import com.vatsense.core.handlers.errorHandler
import com.vatsense.core.handlers.jsonHandler
import com.vatsense.core.http.HttpMethod
import com.vatsense.core.http.HttpResponse
import com.vatsense.core.http.HttpResponse.Handler
import com.vatsense.models.batches.BatchNoParams
import com.vatsense.models.confirmations.ConfirmationResponse
import com.vatsense.services.BatchRequests
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Confirmation numbers: the signed record behind each answered check */
class ConfirmationServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ConfirmationServiceAsync {

    private val errorHandler: Handler<HttpResponse> =
        errorHandler(errorBodyHandler(clientOptions.jsonMapper))

    private val confirmationHandler: Handler<ConfirmationResponse> =
        jsonHandler<ConfirmationResponse>(clientOptions.jsonMapper)

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConfirmationServiceAsync =
        ConfirmationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        confirmationNumber: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConfirmationResponse> {
        // get /confirmations/{confirmation_number}
        if (confirmationNumber.isEmpty()) {
            return CompletableFuture<ConfirmationResponse>().apply {
                completeExceptionally(
                    IllegalArgumentException("`confirmationNumber` must not be empty")
                )
            }
        }
        val request =
            BatchRequests.build(
                clientOptions,
                HttpMethod.GET,
                BatchNoParams,
                "confirmations",
                confirmationNumber,
            )
        val options = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
        return clientOptions.httpClient.executeAsync(request, options).thenApply { response ->
            errorHandler.handle(response).use { confirmationHandler.handle(it) }
        }
    }
}
