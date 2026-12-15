package utils;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.function.Function;


public class PaginatorApp {
    private int current_page = 0;
    private int total_page;
    int size = 5;

    private void setSize(int size) {
        if (size > 0) {
            this.size = size;
        }
    }

    private void setCurrent_page(int current_page) {
        if (current_page >= 0) {
            this.current_page = current_page;
        }
    }

    private void setTotal_page(int total_page) {
        if (total_page > 0) {
            this.total_page = total_page;
        }
    }

    public PaginatorApp(int current_page, int total_page, int size) {
        setSize(size);
        setCurrent_page(current_page);
        setTotal_page(total_page);
    }

    public <T> Page<T> navigate(Function<Pageable, Page<T>> fetcher, int page, String sortBy) {
        setCurrent_page(page);
        Sort sort = (sortBy != null && !sortBy.isBlank()) ? Sort.by(sortBy) : Sort.unsorted();
        Pageable pageable = PageRequest.of(current_page, size, sort);
        Page<T> result = fetcher.apply(pageable);
        setTotal_page(result.getTotalPages());

        if (result.getTotalPages() > 0 && current_page >= result.getTotalPages()) {
            current_page = result.getTotalPages() - 1;
            pageable = PageRequest.of(current_page, size, sort);
            result = fetcher.apply(pageable);
        }

        return result;
    }
}
