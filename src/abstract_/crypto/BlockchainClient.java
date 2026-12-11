package abstract_.crypto;

public class BlockchainClient {
    protected void broadcastTx(String hash) {
        System.out.println("Broadcasting tx: " + hash);
    }
}
