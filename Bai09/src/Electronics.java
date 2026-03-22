class Electronics extends Product{
    private int warrantyMonths;
    public Electronics(String id, String name, int warrantyMonths){
        super(id, name);
        this.warrantyMonths = warrantyMonths;
    }
    public int getWarrantyMonths() {
        return warrantyMonths;
    }
    
    public String getExpiryInfo() {
        return "Thời gian bảo hành: " + warrantyMonths + " tháng";
    }
    
    public String toString() {
        return super.toString() + ", " + getExpiryInfo();
    }
}