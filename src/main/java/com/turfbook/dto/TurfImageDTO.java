//package com.turfbook.dto;
//
//public class TurfImageDTO {
//    public Long imageId;
//    public String base64;
//}

//package com.turfbook.dto;
//
//public class TurfImageDTO {
//    private Long imageId;
//    private String base64;
//
//    public TurfImageDTO(Long imageId, String base64) {
//        this.imageId = imageId;
//        this.base64 = base64;
//    }
//
//    public Long getImageId() { return imageId; }
//    public String getBase64() { return base64; }
//}

package com.turfbook.dto;

public class TurfImageDTO {
    public Long imageId;
    public String base64;

    // Add a public no-arg constructor
    public TurfImageDTO() {}

    // Optional: all-args constructor
    public TurfImageDTO(Long imageId, String base64) {
        this.imageId = imageId;
        this.base64 = base64;
    }
}
