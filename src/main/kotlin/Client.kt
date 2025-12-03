import io.ktor.client.HttpClient
import kotlinx.coroutines.isActive
import kotlinx.coroutines.runBlocking
import kotlinx.rpc.krpc.ktor.client.installKrpc
import kotlinx.rpc.krpc.ktor.client.rpc
import kotlinx.rpc.krpc.ktor.client.rpcConfig
import kotlinx.rpc.krpc.serialization.json.json
import kotlinx.rpc.withService

fun main() = runBlocking {
    val ktorClient = HttpClient {
        installKrpc()
    }

    while (isActive) {
        val client = ktorClient.rpc("ws://localhost:8080/echo") {
            rpcConfig {
                serialization {
                    json()
                }
            }
        }

        val echoSvc: EchoService = client.withService<EchoService>()
        echoSvc.echo("ping")
        client.close()
    }
    ktorClient.close()
}
