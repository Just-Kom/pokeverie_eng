package com.pokeverie.englishshops.mixin;

import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Pseudo
@Mixin(targets = "com.p1nero.pokeverie.entity.merchant.PokeverieMerchantShops", remap = false)
public abstract class PokeverieMerchantShopCategoriesMixin {
    private static final Map<String, String> ENGLISH = Map.ofEntries(
        Map.entry("体型精华", "Size Essences"),
        Map.entry("传送石碑", "Waystones"),
        Map.entry("奇迹交换券", "Wonder Trade Tickets"),
        Map.entry("治疗道具", "Medicine"),
        Map.entry("PP补充道具", "PP Restores"),
        Map.entry("异常状态治疗", "Status Heals"),
        Map.entry("战斗强化", "Battle Boosts"),
        Map.entry("营养补剂", "Vitamins"),
        Map.entry("精灵球", "Poké Balls"),
        Map.entry("宝可梦食物", "Pokémon Food"),
        Map.entry("App SD卡", "App SD Cards"),
        Map.entry("宝可梦手机", "Pokémon Phone"),
        Map.entry("经验与成长", "Experience & Growth"),
        Map.entry("黑市珍品", "Black Market Goods"),
        Map.entry("狩猎地带", "Safari Zone"),
        Map.entry("胡帕环传送", "Hoopa Ring Teleports"),
        Map.entry("缤纷树果", "Berries"),
        Map.entry("矿石与锻材", "Ores & Materials"),
        Map.entry("街机代币", "Arcade Tokens")
    );

    private static String englishCategory(String original) {
        return ENGLISH.getOrDefault(original, original);
    }

    @ModifyArg(
        method = "category(Ljava/lang/String;[Lfr/harmex/cobbledollars/common/api/shop/Offer;)Lfr/harmex/cobbledollars/common/api/shop/Category;",
        at = @At(
            value = "INVOKE",
            target = "Lfr/harmex/cobbledollars/common/api/shop/Category;<init>(Ljava/lang/String;Ljava/util/List;)V",
            remap = false
        ),
        index = 0,
        remap = false
    )
    private static String translateHelperCategory(String original) {
        return englishCategory(original);
    }

    @ModifyArg(
        method = "smartphoneShop()Lfr/harmex/cobbledollars/common/api/shop/Shop;",
        at = @At(
            value = "INVOKE",
            target = "Lfr/harmex/cobbledollars/common/api/shop/Category;<init>(Ljava/lang/String;Ljava/util/List;)V",
            remap = false
        ),
        index = 0,
        remap = false
    )
    private static String translateSmartphoneCategory(String original) {
        return englishCategory(original);
    }
}
