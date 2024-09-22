package com.fitPass.demo.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.entity.Image;

@Getter
@Setter
@NoArgsConstructor
public class ImageDTO {

    private Long id;
    private String path;

    public ImageDTO(Image image){
        this.id = image.getId();
        this.path = image.getPath();
    }

}
