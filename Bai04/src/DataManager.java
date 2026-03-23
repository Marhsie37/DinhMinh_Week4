class DataManager implements IData {
    @Override
    public void show() {  // Bắt buộc phải là public, truoc loi do gan quyen truy cap yeu hon trong khi interface yeu cau la public 
        System.out.println("Show Data");
    }
}