package incedium.placeholder.items

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.player.PlayerEntity
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.item.consume.UseAction
import net.minecraft.util.ActionResult
import net.minecraft.util.Hand
import net.minecraft.world.World

class MagnifyingGlass(settings: Item.Settings) : Item(settings) {
    override fun use(world: World?, user: PlayerEntity?, hand: Hand?): ActionResult? {
        user?.setCurrentHand(hand)
        return ActionResult.CONSUME
    }

    override fun finishUsing(stack: ItemStack?, world: World?, user: LivingEntity?): ItemStack? {
        return stack
    }

    override fun getMaxUseTime(stack: ItemStack?, user: LivingEntity?): Int {
        return 7200
    }

    override fun getUseAction(stack: ItemStack?): UseAction {
        return UseAction.NONE
    }

    override fun onStoppedUsing(stack: ItemStack?, world: World?, user: LivingEntity?, remainingUseTicks: Int): Boolean {
        return false
    }
}