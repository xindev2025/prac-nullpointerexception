package dev.xin.pracnullpointerexception.menu;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class MenuService {

    public String[] getMenuCategories(){
        return new String[] {"tea", "coffee", "bread"};
    }

    // can add nullable
    public  @Nullable String[] getDailySpecials(){
        return new @Nullable String[] {
                "sweets",
                null,
                "spaghetti"
        };
    }

}
