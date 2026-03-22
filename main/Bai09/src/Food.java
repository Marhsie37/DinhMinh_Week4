class Food extends Product{
    private String expiryDate;
    public Food(String id, String name, String expiryDate){
        super(id,name);
        this.expiryDate = expiryDate;
    }
    public String getExpiryDate() {
        return expiryDate;
    }
    
    public String getExpiryInfo() {
        return "Hạn sử dụng: " + expiryDate;
    }
    
    public String toString() {
        return super.toString() + ", " + getExpiryInfo();
    }
}