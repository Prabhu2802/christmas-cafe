package com.christmascafe;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChristmasCafeController {

    @GetMapping({"/", "/index"})
    public String home() {
        return "index";
    }

    @GetMapping("/cakes")
    public String cakes(Model model) {
        model.addAttribute("activePage", "cakes");
        model.addAttribute("pageTitle", "Festive Cakes");
        model.addAttribute("pageDescription", "Freshly baked cakes made for a magical Christmas.");
        model.addAttribute("items", List.of(
            item("Plum Cake", "A rich Christmas classic packed with fruits and festive spices.", "₹ 599", "/images/plum-cake-card.jpg"),
            item("Chocolate Cake", "Moist chocolate sponge layered with smooth chocolate cream.", "₹ 549", "/images/chocolate-cake-card.jpg"),
            item("Christmas Fruit Cake", "Traditional fruit cake with nuts and dried fruits.", "₹ 599", "/images/fruit-cake.jpg"),
            item("Red Velvet Cake", "Soft red velvet layers with a smooth cream-cheese finish.", "₹ 549", "/images/red-velvet.jpg"),
            item("Black Forest Cake", "Layers of soft, moist chocolate sponge filled with rich whipped cream and juicy cherries, finished with delicate chocolate shavings. A timeless treat that makes every celebration sweeter!.", "₹ 599", "/images/black-forest.jpg")
        ));
        return "collection";
    }

    @GetMapping("/drinks")
    public String drinks(Model model) {
        model.addAttribute("activePage", "drinks");
        model.addAttribute("pageTitle", "Christmas Drinks");
        model.addAttribute("pageDescription", "Warm, creamy drinks to make your season brighter.");
        model.addAttribute("items", List.of(
            item("Hot Chocolate", "Warm, creamy and full of holiday cheer.", "₹ 199", "/images/hot-chocolate.jpg"),
            item("Peppermint Mocha", "A festive blend of coffee, chocolate and cool peppermint.", "₹ 229", "/images/peppermint-mocha-card.jpg"),
            item("Cinnamon Latte", "Smooth coffee topped with creamy milk and cinnamon.", "₹ 219", "/images/Cinnamon-Latte.jpg"),
            item("Apple Cider", "Crisp apple cider infused with festive cinnamon, tart cranberry, and sparkling fizz for a refreshing Christmas treat.", "₹ 150", "/images/apple-cider.jpg")
        ));
        return "collection";
    }

    @GetMapping("/decorations")
    public String decorations(Model model) {
        model.addAttribute("activePage", "decorations");
        model.addAttribute("pageTitle", "Christmas Decorations");
        model.addAttribute("pageDescription", "Bring home the sparkle and warmth of Christmas.");
        model.addAttribute("items", List.of(
            item("Christmas Star", "A sparkling star to complete the top of your Christmas tree.", "₹ 249", "/images/christmas-star-card.jpg"),
            item("Serial Bulbs", "Festive string lights to brighten your home and tree.", "₹ 399", "/images/serial-bulbs.jpg"),
            item("Christmas Greeting Cards", "Share warm wishes with a beautifully festive card.", "₹ 49", "/images/greeting-cards.jpg"),
            item("Christmas Tree Decoration", "A festive tabletop tree for your home.", "₹ 499", "/images/tree-decoration.jpg"),
            item("Christmas Ornaments", "Colourful baubles and ornaments for your tree.", "₹ 299", "/images/category-decor-card.jpg"),
            item("Festive Door Wreath", "A welcoming seasonal wreath for your front door.", "₹ 349", "/images/hero-scene.jpg"),
            item("Mini Tabletop Tree", "A little Christmas sparkle for desks and tables.", "₹ 299", "/images/tree-decoration.jpg")
        ));
        return "collection";
    }

    @GetMapping("/specials")
    public String specials(Model model) {
        model.addAttribute("activePage", "specials");
        model.addAttribute("pageTitle", "Christmas Specials");
        model.addAttribute("pageDescription", "Seasonal favourites, baked and prepared with festive cheer.");
        model.addAttribute("items", List.of(
            item("Gingerbread Cookies", "Classic spiced cookies decorated for the season.", "₹ 149", "/images/gingerbread.jpg"),
            item("Christmas Fruit Cake", "Traditional fruit cake with nuts and dried fruits.", "₹ 599", "/images/fruit-cake.jpg"),
            item("Holiday Cookie Box", "A festive assortment of freshly baked gingerbread cookies.", "₹ 299", "/images/category-specials-card.jpg"),
            item("Chocolate Yule Log", "A rich chocolate dessert for the Christmas table.", "₹ 449", "/images/chocolate-cake-card.jpg"),
            item("Hot Chocolate Treat", "Our cosy hot chocolate, perfect for chilly evenings.", "₹ 199", "/images/hot-chocolate.jpg"),
            item("Festive Gift Hamper", "A seasonal selection of café treats, packed for gifting.", "₹ 799", "/images/gift-hamper-card.jpg")
        ));
        return "collection";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("activePage", "contact");
        return "contact";
    }

    private Map<String, String> item(String name, String description, String price, String image) {
        return Map.of("name", name, "description", description, "price", price, "image", image);
    }
}
