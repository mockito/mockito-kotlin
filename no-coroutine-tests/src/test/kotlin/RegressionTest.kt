import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import org.mockito.kotlin.doThrow
import org.mockito.kotlin.mock
import org.mockito.kotlin.shouldBlocking
import org.mockito.kotlin.stubbing
import org.mockito.kotlin.then
import org.mockito.kotlin.verifyBlocking
import org.mockito.kotlin.whenever

class RegressionTest {
    private val a = mock<A>()

    @Test
    fun `should stub synchronous mock in absence of the 'kotlinx-coroutines-core' library`() {
        stubbing(a) {
            on { doSomething() }
                .thenReturn("a")
        }

        assertEquals("a", a.doSomething())
    }

    @Test
    fun `should reverse stub synchronous mock in absence of the 'kotlinx-coroutines-core' library`() {
        doThrow(IllegalStateException()).whenever(a) { doSomething() }

        assertThrows(IllegalStateException::class.java) { a.doSomething() }
    }

    @Test
    fun `should verify synchronous mock in absence of the 'kotlinx-coroutines-core' library`() {
        a.doSomething()

        verifyBlocking(a) { doSomething() }
        then(a).shouldBlocking { doSomething() }
    }
}

interface A {
    fun doSomething(): String
}
