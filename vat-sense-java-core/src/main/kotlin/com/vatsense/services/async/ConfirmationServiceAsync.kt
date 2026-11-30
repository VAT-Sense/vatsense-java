// Confirmations: the signed record behind a confirmation number (December 2026).

package com.vatsense.services.async

import com.vatsense.core.ClientOptions
import com.vatsense.core.RequestOptions
import com.vatsense.models.confirmations.ConfirmationResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Confirmation numbers: the signed record behind each answered check. */
interface ConfirmationServiceAsync {

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConfirmationServiceAsync

    /**
     * The full record behind one of your confirmation numbers, with its signature and `intact`,
     * which says whether the record still matches it. A lookup is never counted. A live key finds
     * live records and a test key test ones; any other number is a 404.
     */
    fun retrieve(confirmationNumber: String): CompletableFuture<ConfirmationResponse> =
        retrieve(confirmationNumber, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        confirmationNumber: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConfirmationResponse>
}
