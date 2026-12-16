package tamaized.voidscape.registry;

import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.regutil.RegUtil;
import tamaized.voidscape.command.VoidCommands;
import tamaized.voidscape.command.WingTypeArgument;

import java.util.function.Supplier;

@Component
public class ModCommands {

	@Autowired
	private VoidCommands voidCommands;

	@Autowired
	private WingTypeArgument wingTypeArgument;

	public final Supplier<SerializableArgument.Type<WingTypeArgument>> WING_TYPE = RegUtil.register(Registries.COMMAND_ARGUMENT_TYPE, "wing_type", () -> wingTypeArgument.type());

	@EventBusPostConstruct(EventBusPostConstruct.Bus.GAME)
	private void init(IEventBus bus) {
		bus.addListener(RegisterCommandsEvent.class, event -> event.getDispatcher().register(voidCommands.factory()));
	}

}
