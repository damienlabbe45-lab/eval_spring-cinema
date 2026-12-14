package controller;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PaginatorController {
    protected int size = 5;

    public void setSize(Integer size) {
        if(size !=null && size >= 2 && size <= 11) this.size = size;
    }


}
