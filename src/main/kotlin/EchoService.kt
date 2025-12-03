import kotlinx.rpc.annotations.Rpc

@Rpc
interface EchoService {
    suspend fun echo(s: String): String
}
