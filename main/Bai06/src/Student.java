class Student implements Comparable<Student>{
    private String name;
    private int id;

    public Student(String name, int id){
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }

    public int compareTo(Student other){
        return Integer.compare(this.id,other.id);
    }

    public String toString(){
        return name + "(" + id + ")";
    }
}