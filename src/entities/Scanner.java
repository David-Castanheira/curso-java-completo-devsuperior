package entities;

import services.ScannerService;

public class Scanner extends Device implements ScannerService {

    public Scanner(String serialNumber) {
        super(serialNumber);
    }

    @Override
    public void processDoc(String doc) {
        System.out.println("Processing scanned document: " + doc);
    }

    @Override
    public String scan() {
        return "Scan result";
    }
}
