
 Java Notes: Abstraction


Core Purpose

Hide complex internal mechanics (HTTP calls, encryption, retries, cloud SDKs, SQL queries) behind a clean, minimal contract so business services don't care how work is done—only what gets done.

Two Layers of Abstraction in Backend Systems

1. Method-Level Abstraction (Hiding Steps Inside a Class):
	• Expose one simple public entry point (processOrderPayment(FoodOrder order)) and hide multi-step execution inside private helpers (checkFraud, generateBankToken, transferFunds).
2. Architectural Abstraction (Interfaces + Composition over Inheritance):
	• Anti-Pattern: Making 12 business services (InvoiceService, ProfileService) extends AbstractStorageProvider. An InvoiceService is not a storage provider—it uses one (has-a).
	• Industry Standard: Define an interface FileStorage (upload, download), build interchangeable implementations (S3FileStorage, GcsFileStorage, LocalDiskFileStorage), and inject private final FileStorage storage; into your business services via constructor.

Production Code Reference (Composition + Abstraction)

java
// 1. Clean boundary contract
public interface FileStorage {
    String upload(String fileName, byte[] data);
}

// 2. Swappable infrastructure implementations
public class S3FileStorage implements FileStorage {
    @Override
    public String upload(String fileName, byte[] data) { /* AWS S3 SDK logic */ return "s3://..."; }
}

// 3. Business service decoupled from AWS/GCP details
public class InvoiceService {
    private final FileStorage storage; // Composition ("has-a")

    public InvoiceService(FileStorage storage) {
        this.storage = storage;
    }

    public void saveInvoice(String id, byte[] pdf) {
        storage.upload(id + ".pdf", pdf); // Zero knowledge of AWS vs GCP
    }
}
Use code with caution.