
public class OnSiteCourse extends Course {
    private String room;
    private int maxQuota;

    public OnSiteCourse(String title, int duration, String professor, String room, int maxQuota) {
        super(title, duration, professor);
        this.room = room;
        this.maxQuota = maxQuota;
    }

    @Override
    public String showInformation() {
        return "[On Site] " + getTitle() + " (" + getDuration() + " hs) - Professor: "
                + getProfessor() + " - Room: " + room + ", Quota: " + maxQuota;
    }
}