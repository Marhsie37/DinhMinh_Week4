import java.util.*;
class Library {
    private String libraryName;
    private Map<String,LibrarySection<? extends MediaItem>> sections;
    public Library(String libraryName){
        this.libraryName = libraryName;
        this.sections = new HashMap<>();
    } 
    public <T extends MediaItem> void addSection(String sectionName, LibrarySection<T> section){
        sections.put(sectionName, section);
        System.out.println("Da tao ra khu vuc: " + sectionName);
    }
    public LibrarySection<? extends MediaItem> getSection(String sectionName) {
        return sections.get(sectionName);
    }
    public void displaySectionInfo(String sectionName) {
        LibrarySection<? extends MediaItem> section = sections.get(sectionName);
        if (section != null) {
            section.displayAll();
        } else {
            System.out.println("Không tìm thấy khu vực: " + sectionName);
        }
    }
}