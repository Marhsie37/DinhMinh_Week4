abstract class Product{
    protected String id;
    protected String name;
    public Product(String id, String name){
        this.id = id;
        this.name = name;
    }
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    public abstract String getExpiryInfo();
    public String toString() {
        return "ID: " + id + ", Name: " + name;
    }
}
