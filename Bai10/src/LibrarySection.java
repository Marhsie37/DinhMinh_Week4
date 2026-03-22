import java.util.*;
class LibrarySection<T extends MediaItem>{
    private String sectionName;
    private List<T> items;
    public LibrarySection(String sectionName){
        this.sectionName = sectionName;
        this.items = new ArrayList<>();

    }
    public boolean addItem(T item){
        for (T existingItem : items){
            if (existingItem.getId().equals(item.getId())) {
                System.out.println("Error: Da ton tai tai lieu voi ma: " + item.getId() + " trong " + sectionName);
                return false;
            }
            
        }
        items.add(item);
        System.out.println("Da them: " + item.getDetails() + " vao " + sectionName);
        return true;
    }
    public boolean removeItem(String id){
        Iterator<T> iterator = items.iterator();
        while (iterator.hasNext()){
            T item = iterator.next();
            if (item.getId().equals(id)){
                iterator.remove();
                System.out.println("Da xoa: " + item.getTitle() + " khoi " + sectionName);
                return true;
            }
        }
        System.out.println("Khong tim thay tai lieu voi ma: " + id + " trong " + sectionName);
        return false;
    }
    public void displayAll(){
        System.out.println(sectionName.toUpperCase());
        if (items.isEmpty()){
            System.out.println("Khu vuc nay hien dang trong");
        }
        else {
            System.out.println("Danh sach tai lieu:");
            for (int i = 0; i < items.size(); i++){
                System.out.print((i + 1) + ". ");
                items.get(i).display();
            }
        }
    }
    public T findById(String id){
        for (T item : items){
            if (item.getId().equals(id)){
                return item;
            }
        }
        return null;

    }
    public List<T> searchByTitle(String keyword) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }
    public int getItemCount() {
        return items.size();
    }
    
    public String getSectionName() {
        return sectionName;
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }   
}