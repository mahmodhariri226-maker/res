package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class NazarethData {

    private static final List<Restaurant> restaurants = new ArrayList<>();

    static {
        restaurants.add(new Restaurant(
                "naz_1",
                "مطعم تشرين (Tishreen)",
                "شرقي وغربي فاخر",
                "من أشهر مطاعم الناصرة يقدم أشهى الأطباق الشرقية والإيطالية بأجواء دافئة ومميزة.",
                "الناصرة - منطقة العين (Near Mary's Well)",
                "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600",
                4.9,
                "04-655-1234"
        ));

        restaurants.add(new Restaurant(
                "naz_2",
                "ديوان السرايا (Diwan Al Saraya)",
                "حلويات وتراث شرقي",
                "مطعم وتراث دافئ بقلب البلدة القديمة في الناصرة، يقدم الكنافة والحلويات والمشروبات الشرقية الاصيلة.",
                "الناصرة - البلدة القديمة (Old City Nazareth)",
                "https://images.unsplash.com/photo-1555396273-367ea4eb4db5?w=600",
                4.8,
                "04-601-5678"
        ));

        restaurants.add(new Restaurant(
                "naz_3",
                "مطعم الحكورة (Al Hakura)",
                "مشويات شرقية ومأكولات شامية",
                "تجربة طعام شامية اصيلة في الناصرة مع جلسات عائلية ممتازة وأفضل أطباق المشاوي والمقبلات.",
                "الناصرة - وسط البلد",
                "https://images.unsplash.com/photo-1544025162-d76694265947?w=600",
                4.7,
                "04-657-9988"
        ));

        restaurants.add(new Restaurant(
                "naz_4",
                "مطعم السلطان (Al Sultan Grill)",
                "مشويات ومأكولات سريعة",
                "المكان المثالي للوجبات السريعة الفاخرة والمشاوي الطازجة يومياً في قلب الناصرة.",
                "الناصرة - شارع بولس السادس (Paul VI Street)",
                "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=600",
                4.6,
                "04-646-3322"
        ));

        restaurants.add(new Restaurant(
                "naz_5",
                "مطعم شواطئنا (Shawatina Nazareth)",
                "مأكولات بحرية وأسماك ومشاوي",
                "أفخم مطاعم الأسماك والمأكولات البحرية والمشاوي الطازجة في الناصرة بأجواء راقية.",
                "الناصرة - مدخل المدينة الرئيسي",
                "https://images.unsplash.com/photo-1534422298391-e4f8c172dddb?w=600",
                4.9,
                "04-608-1122"
        ));

        restaurants.add(new Restaurant(
                "naz_6",
                "مطعم الرضا (El Reda)",
                "مأكولات تراثية وثقافية",
                "مطعم ومقهى تراثي عريق بقلب البلدة القديمة بالناصرة يمزج بين الفن والأكل التراثي الفاخر.",
                "الناصرة - البلدة القديمة (قرب كنيسة البشارة)",
                "https://images.unsplash.com/photo-1514933651103-005eec06c04b?w=600",
                4.8,
                "04-655-5544"
        ));

        restaurants.add(new Restaurant(
                "naz_7",
                "مطعم فحم ولهب (Fahem & Lahab)",
                "مشويات فاخرة وستيكات",
                "أشهى وجبات اللحوم المشوية على الفحم والستيكات الطازجة مع أفضل المقبلات في الناصرة.",
                "الناصرة - الحي الشرقي",
                "https://images.unsplash.com/photo-1558030006-450675393462?w=600",
                4.7,
                "04-647-8899"
        ));
    }

    public static List<Restaurant> getNazarethRestaurants() {
        return new ArrayList<>(restaurants);
    }

    public static void addRestaurant(Restaurant restaurant) {
        restaurants.add(0, restaurant);
    }

    public static void deleteRestaurant(String id) {
        restaurants.removeIf(r -> r.getId().equals(id));
    }

    public static List<FoodItem> getMenuForRestaurant(String restaurantId) {
        List<FoodItem> menu = new ArrayList<>();
        if ("naz_1".equals(restaurantId) || restaurantId == null) {
            menu.add(new FoodItem("f1", "naz_1", "ستيك فيليه بقر بالصلصة", "طبق لحم فيليه مشوي مع خضار سوتيه وصلصة الفطر", 85.0, "https://images.unsplash.com/photo-1544025162-d76694265947?w=400"));
            menu.add(new FoodItem("f2", "naz_1", "باستا الفريدو بالدجاج", "معكرونة فيتوتشيني مع كريمة الطهي والدجاج الفاخر", 55.0, "https://images.unsplash.com/photo-1621996346565-e3d5d6288334?w=400"));
            menu.add(new FoodItem("f3", "naz_1", "سلاطة التشرين الخاصة", "خضار طازجة مع الجبن المشوي وصلصة البلساميك", 40.0, "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400"));
        } else if ("naz_2".equals(restaurantId)) {
            menu.add(new FoodItem("f4", "naz_2", "كنافة نابلسية بالجبن", "كنافة طازجة وساخنة مع الجبن والقطر الفاخر", 30.0, "https://images.unsplash.com/photo-1579372786545-d24232daf58c?w=400"));
            menu.add(new FoodItem("f5", "naz_2", "قهوة عربية مع الهيل", "إبريق قهوة عربية اصيلة مع التمر والقطع التراثية", 20.0, "https://images.unsplash.com/photo-1514432324607-a09d9b4aefdd?w=400"));
        } else if ("naz_5".equals(restaurantId)) {
            menu.add(new FoodItem("f8", "naz_5", "سمك دنيلس مشوي", "سمك دنيلس طازج مشوي مع التتبيلة والليمون والبطاطا", 90.0, "https://images.unsplash.com/photo-1534422298391-e4f8c172dddb?w=400"));
            menu.add(new FoodItem("f9", "naz_5", "وجبة جمبري مقلي فاخر", "قطع جمبري مقرمشة مع الصلصة الخاصة", 95.0, "https://images.unsplash.com/photo-1565680018434-b513d5e5fd47?w=400"));
        } else {
            menu.add(new FoodItem("f6", restaurantId, "وجبة مشاوي مشكلة (1 كغم)", "كباب، ششطاووق، وريش غنم مع المقبلات والخبز الساخن", 140.0, "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=400"));
            menu.add(new FoodItem("f7", restaurantId, "طبق حمص بالشاورما", "حمص الناصرة الاصيل يعلوه شاورما الدجاج الساخنة", 45.0, "https://images.unsplash.com/photo-1541518763669-27fef04b14ea?w=400"));
        }
        return menu;
    }
}
