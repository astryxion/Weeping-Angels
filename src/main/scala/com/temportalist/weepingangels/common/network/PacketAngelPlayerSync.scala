package com.temportalist.weepingangels.common.network

import com.temportalist.origin.foundation.common.network.IPacket
import com.temportalist.origin.internal.common.extended.ExtendedEntityHandler
import com.temportalist.weepingangels.common.extended.AngelPlayer
import cpw.mods.fml.common.network.simpleimpl.{IMessage, IMessageHandler, MessageContext}
import cpw.mods.fml.relauncher.{Side, SideOnly}
import net.minecraft.client.Minecraft
import net.minecraft.nbt.NBTTagCompound

/**
 * Server-to-client sync for [[AngelPlayer]] extended data.
 * Origin's PacketExtendedSync only supports client-to-server.
 */
class PacketAngelPlayerSync extends IPacket {

	def this(uniqueIdentifier: String, data: Any*) {
		this()
		this.add(uniqueIdentifier)
		data.foreach(this.addAny)
	}

	override def getReceivableSide: Side = Side.CLIENT

}

object PacketAngelPlayerSync {

	@SideOnly(Side.CLIENT)
	class Handler extends IMessageHandler[PacketAngelPlayerSync, IMessage] {

		@SideOnly(Side.CLIENT)
		override def onMessage(message: PacketAngelPlayerSync, ctx: MessageContext): IMessage = {
			val player = Minecraft.getMinecraft.thePlayer
			if (player == null) return null

			val angelPlayer = ExtendedEntityHandler.getExtended(player, classOf[AngelPlayer])
			if (angelPlayer == null) return null

			val id = message.get[String]
			if (id.isEmpty) {
				angelPlayer.loadNBTData(message.get[NBTTagCompound])
			}
			else {
				angelPlayer.applySyncFromPacket(id, message)
			}
			null
		}

	}

}
