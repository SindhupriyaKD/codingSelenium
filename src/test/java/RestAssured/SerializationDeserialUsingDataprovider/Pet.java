package RestAssured.SerializationDeserialUsingDataprovider;

import java.util.List;

public class Pet {

    private int id;
    private Category category;
    private String name;
    private List<String> photoUrls;
    private List<Tags> tags;
    private String status;

    public Pet() {}

    public Pet(int id, Category category, String name,
               List<String> photoUrls, List<Tags> tags,
               String status) {

        this.id = id;
        this.category = category;
        this.name = name;
        this.photoUrls = photoUrls;
        this.tags = tags;
        this.status = status;
    }

    public int getId() { return id; }

    public Category getCategory() { return category; }

    public String getName() { return name; }

    public List<String> getPhotoUrls() { return photoUrls; }

    public List<Tags> getTags() { return tags; }

    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }

    public void setCategory(Category category) { this.category = category; }

    public void setName(String name) { this.name = name; }

    public void setPhotoUrls(List<String> photoUrls) { this.photoUrls = photoUrls; }

    public void setTags(List<Tags> tags) { this.tags = tags; }

    public void setStatus(String status) { this.status = status; }
}