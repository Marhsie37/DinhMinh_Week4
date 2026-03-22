import java.util.*;
class Warehouse<T extends Product>{
    private List<T> items;
    private String name;
    public Warehouse(String name) {
        this.name = name;
        this.items = new ArrayList<>();
    }
    public void addItem(T item){
        items.add(item);
        System.out.println("Da nhap kho: " + item.getName() + " vào " + name);
    }
    public boolean removeItem(String id){
        Iterator<T> iterator = items.iterator();
        while (iterator.hasNext()){ //ko dung for each duoc vi ko the xoa phan tu khi dang duyet danh sach
            T item = iterator.next();
            if (item.getId().equals(id)){
                iterator.remove();
                System.out.println("Da xuat kho: " + item.getName() + " khoi " + name);
                return true;
            }
        }
        System.out.println("Khong tim thay san pham co ma: " + id + " trong " + name);
        return false;
    }
    public void inventory(){
        System.out.println("Kiem ke kho hang " + name.toUpperCase() );
        if (items.isEmpty()){
            System.out.println("Kho dang trong");
        }
        else{
            for (T item : items){
                System.out.println(item.getName() + " - " + item.getExpiryInfo());
            }
        }
        System.out.println("Tong so mat hang: " + items.size());
    }
    public int getItemCount() {
        return items.size();
    }
    
    public String getName() {
        return name;
    }

    public List<T> searchByName(String keyword){
        List<T> result = new ArrayList<>();
        for (T item : items){
            if (item.getName().toLowerCase().contains(keyword.toLowerCase())){
                result.add(item);
            }
        }
        return result;
    }
}