class DVD extends MediaItem{
    private String director;
    private int duration;
    public DVD(String id, String title, String director, int duration){
        super(id,title);
        this.director = director;
        this.duration = duration;
    }
    public String getDirector() {
        return director;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public String getDetails() {
        return title + " - " + director + " - " + duration + " phút";
    }
    
    public String toString() {
        return super.toString() + ", Director: " + director + ", Duration: " + duration + " mins";
    }
}