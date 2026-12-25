package com.medeah.common;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class PageResult<T> {
    private long total;
    private List<T> data;

    private PageResult(long total, List<T> data) {
        this.total = total;
        this.data = data;
    }

    public static <T> PageResult<T> of(long total, List<T> data) {
        return new PageResult<>(total, data);
    }
}
