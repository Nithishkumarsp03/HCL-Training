static double safeFetch(String supplierName) {
    try {
        return SupplierService.fetchPrice(supplierName);
    } catch (RuntimeException e) {
        System.out.println(
                supplierName + " failed: " + e.getMessage()
        );
        return 0.0;
    }
}