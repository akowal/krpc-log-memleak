import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.routing.routing
import kotlinx.rpc.krpc.ktor.server.Krpc
import kotlinx.rpc.krpc.ktor.server.rpc
import kotlinx.rpc.krpc.serialization.json.json

fun main() {
    embeddedServer(Netty, port = 8080) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    install(Krpc)

    routing {
        rpc("/echo") {
            rpcConfig {
                serialization {
                    json()
                }
            }

            registerService<EchoService> { EchoServiceImpl }
        }
    }
}

object EchoServiceImpl : EchoService {
    override suspend fun echo(s: String): String {
        return s
    }
}
