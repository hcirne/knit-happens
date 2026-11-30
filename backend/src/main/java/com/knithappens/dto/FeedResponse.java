package com.knithappens.dto;

import java.util.List;

/** One page of the feed. An empty list means "no projects yet" (UC-03, alternative flow A1). */
public record FeedResponse(List<ProjectCardResponse> projects, int page, boolean hasNext) {
}
