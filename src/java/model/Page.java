package model;

import java.util.List;

public class Page<T> {

    private List<T> content;
    private int page;
    private int pageSize;
    private int total;
    private int totalPages;

    public Page(List<T> content, int page, int pageSize, int total) {
        this.content = content;
        this.page = page;
        this.pageSize = pageSize;
        this.total = total;
        this.totalPages = (int) Math.ceil((double) total / pageSize);
    }

    public List<T> getContent() {
        return content;
    }

    public int getPage() {
        return page;
    }

    public int getTotalPages() {
        return totalPages;
    }
}
