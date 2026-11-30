// Confirmations: the signed record behind a confirmation number (December 2026).

package com.vatsense.models.confirmations

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.vatsense.core.ExcludeMissing
import com.vatsense.core.JsonField
import com.vatsense.core.JsonMissing
import com.vatsense.core.JsonValue
import java.util.Collections
import java.util.Objects
import java.util.Optional

/** The signed record behind a confirmation number. */
class Confirmation
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val confirmationNumber: JsonField<String>,
    private val issuedAt: JsonField<String>,
    private val accountId: JsonField<Long>,
    private val requestId: JsonField<String>,
    private val test: JsonField<Boolean>,
    private val kind: JsonField<String>,
    private val number: JsonField<String>,
    private val requesterNumber: JsonField<String>,
    private val valid: JsonField<Boolean>,
    private val companyName: JsonField<String>,
    private val companyAddress: JsonField<String>,
    private val consultationNumber: JsonField<String>,
    private val source: JsonField<String>,
    private val method: JsonField<String>,
    private val register: JsonField<String>,
    private val registerVersion: JsonField<String>,
    private val sourceAnsweredAt: JsonField<String>,
    private val servedFromCache: JsonField<Boolean>,
    private val matchResult: JsonField<String>,
    private val keyVersion: JsonField<Long>,
    private val format: JsonField<Long>,
    private val accountCommitment: JsonField<String>,
    private val accountSalt: JsonField<String>,
    private val companyDigest: JsonField<String>,
    private val companySalt: JsonField<String>,
    private val digest: JsonField<String>,
    private val signature: JsonField<String>,
    private val intact: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("confirmation_number")
        @ExcludeMissing
        confirmationNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("issued_at") @ExcludeMissing issuedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("account_id") @ExcludeMissing accountId: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("request_id") @ExcludeMissing requestId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("test") @ExcludeMissing test: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("kind") @ExcludeMissing kind: JsonField<String> = JsonMissing.of(),
        @JsonProperty("number") @ExcludeMissing number: JsonField<String> = JsonMissing.of(),
        @JsonProperty("requester_number")
        @ExcludeMissing
        requesterNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("valid") @ExcludeMissing valid: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("company_name")
        @ExcludeMissing
        companyName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("company_address")
        @ExcludeMissing
        companyAddress: JsonField<String> = JsonMissing.of(),
        @JsonProperty("consultation_number")
        @ExcludeMissing
        consultationNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("source") @ExcludeMissing source: JsonField<String> = JsonMissing.of(),
        @JsonProperty("method") @ExcludeMissing method: JsonField<String> = JsonMissing.of(),
        @JsonProperty("register") @ExcludeMissing register: JsonField<String> = JsonMissing.of(),
        @JsonProperty("register_version")
        @ExcludeMissing
        registerVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("source_answered_at")
        @ExcludeMissing
        sourceAnsweredAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("served_from_cache")
        @ExcludeMissing
        servedFromCache: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("match_result")
        @ExcludeMissing
        matchResult: JsonField<String> = JsonMissing.of(),
        @JsonProperty("key_version") @ExcludeMissing keyVersion: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("format") @ExcludeMissing format: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("account_commitment")
        @ExcludeMissing
        accountCommitment: JsonField<String> = JsonMissing.of(),
        @JsonProperty("account_salt")
        @ExcludeMissing
        accountSalt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("company_digest")
        @ExcludeMissing
        companyDigest: JsonField<String> = JsonMissing.of(),
        @JsonProperty("company_salt")
        @ExcludeMissing
        companySalt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("digest") @ExcludeMissing digest: JsonField<String> = JsonMissing.of(),
        @JsonProperty("signature") @ExcludeMissing signature: JsonField<String> = JsonMissing.of(),
        @JsonProperty("intact") @ExcludeMissing intact: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        confirmationNumber,
        issuedAt,
        accountId,
        requestId,
        test,
        kind,
        number,
        requesterNumber,
        valid,
        companyName,
        companyAddress,
        consultationNumber,
        source,
        method,
        register,
        registerVersion,
        sourceAnsweredAt,
        servedFromCache,
        matchResult,
        keyVersion,
        format,
        accountCommitment,
        accountSalt,
        companyDigest,
        companySalt,
        digest,
        signature,
        intact,
        mutableMapOf(),
    )

    /** The confirmation number, `VS-` (or `VS-TEST-` for a test key) and three groups of four. */
    fun confirmationNumber(): String = confirmationNumber.getRequired("confirmation_number")

    /** Returns the raw JSON value of [confirmationNumber]. */
    @JsonProperty("confirmation_number")
    @ExcludeMissing
    fun _confirmationNumber(): JsonField<String> = confirmationNumber

    /** When the number was issued (UTC, ISO 8601 with microseconds). */
    fun issuedAt(): Optional<String> = issuedAt.getOptional("issued_at")

    /** Returns the raw JSON value of [issuedAt]. */
    @JsonProperty("issued_at") @ExcludeMissing fun _issuedAt(): JsonField<String> = issuedAt

    /** Your account's id. */
    fun accountId(): Optional<Long> = accountId.getOptional("account_id")

    /** Returns the raw JSON value of [accountId]. */
    @JsonProperty("account_id") @ExcludeMissing fun _accountId(): JsonField<Long> = accountId

    /** The checking request's id, as its `X-Request-Id` header gave it. */
    fun requestId(): Optional<String> = requestId.getOptional("request_id")

    /** Returns the raw JSON value of [requestId]. */
    @JsonProperty("request_id") @ExcludeMissing fun _requestId(): JsonField<String> = requestId

    /** Whether a test key made the check. */
    fun test(): Optional<Boolean> = test.getOptional("test")

    /** Returns the raw JSON value of [test]. */
    @JsonProperty("test") @ExcludeMissing fun _test(): JsonField<Boolean> = test

    /** `vat` or `eori`. */
    fun kind(): Optional<String> = kind.getOptional("kind")

    /** Returns the raw JSON value of [kind]. */
    @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonField<String> = kind

    /** The number checked, with its country code. */
    fun number(): Optional<String> = number.getOptional("number")

    /** Returns the raw JSON value of [number]. */
    @JsonProperty("number") @ExcludeMissing fun _number(): JsonField<String> = number

    /** The requester VAT number sent with the check, if any. */
    fun requesterNumber(): Optional<String> = requesterNumber.getOptional("requester_number")

    /** Returns the raw JSON value of [requesterNumber]. */
    @JsonProperty("requester_number")
    @ExcludeMissing
    fun _requesterNumber(): JsonField<String> = requesterNumber

    /** The answer: whether the number was valid. */
    fun valid(): Optional<Boolean> = valid.getOptional("valid")

    /** Returns the raw JSON value of [valid]. */
    @JsonProperty("valid") @ExcludeMissing fun _valid(): JsonField<Boolean> = valid

    /** The company name as the answer gave it. */
    fun companyName(): Optional<String> = companyName.getOptional("company_name")

    /** Returns the raw JSON value of [companyName]. */
    @JsonProperty("company_name")
    @ExcludeMissing
    fun _companyName(): JsonField<String> = companyName

    /** The company address as the answer gave it. */
    fun companyAddress(): Optional<String> = companyAddress.getOptional("company_address")

    /** Returns the raw JSON value of [companyAddress]. */
    @JsonProperty("company_address")
    @ExcludeMissing
    fun _companyAddress(): JsonField<String> = companyAddress

    /** The official consultation number, when the check had one. */
    fun consultationNumber(): Optional<String> =
        consultationNumber.getOptional("consultation_number")

    /** Returns the raw JSON value of [consultationNumber]. */
    @JsonProperty("consultation_number")
    @ExcludeMissing
    fun _consultationNumber(): JsonField<String> = consultationNumber

    /** Which official service answered, such as `vies` or `gb`. */
    fun source(): Optional<String> = source.getOptional("source")

    /** Returns the raw JSON value of [source]. */
    @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<String> = source

    /** How the source was reached, where recorded. */
    fun method(): Optional<String> = method.getOptional("method")

    /** Returns the raw JSON value of [method]. */
    @JsonProperty("method") @ExcludeMissing fun _method(): JsonField<String> = method

    /** The national register that answered, where one did. */
    fun register(): Optional<String> = register.getOptional("register")

    /** Returns the raw JSON value of [register]. */
    @JsonProperty("register") @ExcludeMissing fun _register(): JsonField<String> = register

    /** The date of the register's copy that answered, where one did. */
    fun registerVersion(): Optional<String> = registerVersion.getOptional("register_version")

    /** Returns the raw JSON value of [registerVersion]. */
    @JsonProperty("register_version")
    @ExcludeMissing
    fun _registerVersion(): JsonField<String> = registerVersion

    /** When the source gave the answer (UTC, ISO 8601 with microseconds). */
    fun sourceAnsweredAt(): Optional<String> = sourceAnsweredAt.getOptional("source_answered_at")

    /** Returns the raw JSON value of [sourceAnsweredAt]. */
    @JsonProperty("source_answered_at")
    @ExcludeMissing
    fun _sourceAnsweredAt(): JsonField<String> = sourceAnsweredAt

    /** Whether the answer was served from a recent answer instead of a fresh call. */
    fun servedFromCache(): Optional<Boolean> = servedFromCache.getOptional("served_from_cache")

    /** Returns the raw JSON value of [servedFromCache]. */
    @JsonProperty("served_from_cache")
    @ExcludeMissing
    fun _servedFromCache(): JsonField<Boolean> = servedFromCache

    /** The overall company details match result, when the check sent `match_` details. */
    fun matchResult(): Optional<String> = matchResult.getOptional("match_result")

    /** Returns the raw JSON value of [matchResult]. */
    @JsonProperty("match_result")
    @ExcludeMissing
    fun _matchResult(): JsonField<String> = matchResult

    /** The version of the signing key. */
    fun keyVersion(): Optional<Long> = keyVersion.getOptional("key_version")

    /** Returns the raw JSON value of [keyVersion]. */
    @JsonProperty("key_version") @ExcludeMissing fun _keyVersion(): JsonField<Long> = keyVersion

    /** The record's format version. */
    fun format(): Optional<Long> = format.getOptional("format")

    /** Returns the raw JSON value of [format]. */
    @JsonProperty("format") @ExcludeMissing fun _format(): JsonField<Long> = format

    /** Format 2: the salted digest of the account link. */
    fun accountCommitment(): Optional<String> = accountCommitment.getOptional("account_commitment")

    /** Returns the raw JSON value of [accountCommitment]. */
    @JsonProperty("account_commitment")
    @ExcludeMissing
    fun _accountCommitment(): JsonField<String> = accountCommitment

    /** Format 2: the salt of the account link (base64). */
    fun accountSalt(): Optional<String> = accountSalt.getOptional("account_salt")

    /** Returns the raw JSON value of [accountSalt]. */
    @JsonProperty("account_salt")
    @ExcludeMissing
    fun _accountSalt(): JsonField<String> = accountSalt

    /** Format 2: the salted digest of the company name and address. */
    fun companyDigest(): Optional<String> = companyDigest.getOptional("company_digest")

    /** Returns the raw JSON value of [companyDigest]. */
    @JsonProperty("company_digest")
    @ExcludeMissing
    fun _companyDigest(): JsonField<String> = companyDigest

    /** Format 2: the salt of the company details (base64); null once they were removed. */
    fun companySalt(): Optional<String> = companySalt.getOptional("company_salt")

    /** Returns the raw JSON value of [companySalt]. */
    @JsonProperty("company_salt")
    @ExcludeMissing
    fun _companySalt(): JsonField<String> = companySalt

    /** The SHA-256 of the signed record (hex). */
    fun digest(): Optional<String> = digest.getOptional("digest")

    /** Returns the raw JSON value of [digest]. */
    @JsonProperty("digest") @ExcludeMissing fun _digest(): JsonField<String> = digest

    /** The Ed25519 signature of the digest (base64). */
    fun signature(): Optional<String> = signature.getOptional("signature")

    /** Returns the raw JSON value of [signature]. */
    @JsonProperty("signature") @ExcludeMissing fun _signature(): JsonField<String> = signature

    /** Whether the stored record still matches its signature. */
    fun intact(): Optional<Boolean> = intact.getOptional("intact")

    /** Returns the raw JSON value of [intact]. */
    @JsonProperty("intact") @ExcludeMissing fun _intact(): JsonField<Boolean> = intact

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Confirmation &&
            confirmationNumber == other.confirmationNumber &&
            issuedAt == other.issuedAt &&
            accountId == other.accountId &&
            requestId == other.requestId &&
            test == other.test &&
            kind == other.kind &&
            number == other.number &&
            requesterNumber == other.requesterNumber &&
            valid == other.valid &&
            companyName == other.companyName &&
            companyAddress == other.companyAddress &&
            consultationNumber == other.consultationNumber &&
            source == other.source &&
            method == other.method &&
            register == other.register &&
            registerVersion == other.registerVersion &&
            sourceAnsweredAt == other.sourceAnsweredAt &&
            servedFromCache == other.servedFromCache &&
            matchResult == other.matchResult &&
            keyVersion == other.keyVersion &&
            format == other.format &&
            accountCommitment == other.accountCommitment &&
            accountSalt == other.accountSalt &&
            companyDigest == other.companyDigest &&
            companySalt == other.companySalt &&
            digest == other.digest &&
            signature == other.signature &&
            intact == other.intact &&
            additionalProperties == other.additionalProperties
    }

    override fun hashCode(): Int =
        Objects.hash(
            confirmationNumber,
            issuedAt,
            accountId,
            requestId,
            test,
            kind,
            number,
            requesterNumber,
            valid,
            companyName,
            companyAddress,
            consultationNumber,
            source,
            method,
            register,
            registerVersion,
            sourceAnsweredAt,
            servedFromCache,
            matchResult,
            keyVersion,
            format,
            accountCommitment,
            accountSalt,
            companyDigest,
            companySalt,
            digest,
            signature,
            intact,
            additionalProperties,
        )

    override fun toString() =
        "Confirmation{confirmationNumber=$confirmationNumber, issuedAt=$issuedAt, accountId=$accountId, requestId=$requestId, test=$test, kind=$kind, number=$number, requesterNumber=$requesterNumber, valid=$valid, companyName=$companyName, companyAddress=$companyAddress, consultationNumber=$consultationNumber, source=$source, method=$method, register=$register, registerVersion=$registerVersion, sourceAnsweredAt=$sourceAnsweredAt, servedFromCache=$servedFromCache, matchResult=$matchResult, keyVersion=$keyVersion, format=$format, accountCommitment=$accountCommitment, accountSalt=$accountSalt, companyDigest=$companyDigest, companySalt=$companySalt, digest=$digest, signature=$signature, intact=$intact, additionalProperties=$additionalProperties}"
}
