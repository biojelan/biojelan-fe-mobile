package id.biojelan.app.data.remote

import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DtosSerializationTest {
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
        isLenient = true
        explicitNulls = false
        encodeDefaults = true
    }

    @Test
    fun parsesLaravelDecimalFloatAndStringNumbers() {
        val raw = """
            {
              "transaction_id": 42,
              "agent_id": "agt-007",
              "client_id": null,
              "agent_name": "Agen Maju",
              "volume_liter": "12.5",
              "price": 6500.0,
              "total_price": "81250.0",
              "status": "PENDING"
            }
        """.trimIndent()

        val dto = json.decodeFromString(TransactionDto.serializer(), raw)
        assertEquals("42", dto.transactionId)
        assertEquals("agt-007", dto.agenId)
        assertEquals("", dto.klienId)
        assertEquals("Agen Maju", dto.agenName)
        assertEquals(12.5, dto.volumeLiter)
        assertEquals(6500L, dto.price)
        assertEquals(81250L, dto.totalPrice)
    }

    @Test
    fun parsesPickupWithAgentIdAliasAndFlexibleBoolean() {
        val raw = """
            {
              "pickup_id": "pkp-007",
              "agent_id": 99,
              "status": "OTW"
            }
        """.trimIndent()

        val dto = json.decodeFromString(PickupStatusDto.serializer(), raw)
        assertEquals("pkp-007", dto.pickupId)
        assertEquals("99", dto.agenId)
        assertEquals("OTW", dto.status)

        val userRaw = """{"user_id": 1, "is_verified": 1, "is_active": "true"}"""
        val user = json.decodeFromString(UserDto.serializer(), userRaw)
        assertEquals("1", user.userId)
        assertTrue(user.isVerified)
        assertTrue(user.isActive)
    }
}
