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

    public PaginatorApp(int number, int total_page, boolean bool) {
        if(bool){
            setCurrent_page(number);
        }
        else{
            setSize(number);
        }

        setTotal_page(total_page);
    }

    public PaginatorApp(int total_page) {
        setTotal_page(total_page);
    }

    public <T> Page<T> navigate(Function<Pageable, Page<T>> fetcher, int page) {
        setCurrent_page(page);
        Page<T> result = fetcher.apply(PageRequest.of(current_page, size, Sort.by("id")));
        setTotal_page(result.getTotalPages());

        if (result.getTotalPages() > 0 && current_page >= result.getTotalPages()) {
            current_page = result.getTotalPages() - 1;
            result = fetcher.apply(PageRequest.of(current_page, size, Sort.by("id")));
        }

        return result;
    }
}
