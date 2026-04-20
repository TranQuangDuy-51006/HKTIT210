package re.hktit210.dto;

import jakarta.validation.constraints.*;

public class AttractionDTO {

    private Long id;

    @NotBlank(message = "Ten Khong duoc de trong")
    @Size(min = 10, max = 200, message = "Ten phai dai tu 10 den 200 ky tu")
    private String name;

    @NotBlank(message = "Khong duoc de trong")
    private String location;

    private String description;

    @NotNull(message = "Khong duoc de trong")
    @DecimalMin(value = "1.0", message = "Rating >= 1.0")
    @DecimalMax(value = "5.0", message = "Rating <= 5.0")
    private Double rating;

    private String coverImage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}