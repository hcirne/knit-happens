package com.knithappens.dto;

import com.knithappens.model.Photo;

/** The one place that knows where the browser can load a photo from. */
final class PhotoUrls {

    private PhotoUrls() {
    }

    static String of(Photo photo) {
        return "/api/uploads/" + photo.getFileName();
    }
}
