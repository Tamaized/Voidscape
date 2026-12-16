package tamaized.voidscape.command;

import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.arguments.StringRepresentableArgument;
import net.minecraft.util.StringRepresentable;
import tamaized.beanification.Component;
import tamaized.voidscape.data.Insanity;

@Component
public class WingTypeArgument extends StringRepresentableArgument<Insanity.WingType> {

	private final SerializableArgument.Type<WingTypeArgument> type = SerializableArgument.singletonType(this);

	public WingTypeArgument() {
		super(StringRepresentable.fromEnum(Insanity.WingType::values), Insanity.WingType::values);
	}

	@Override
	public SerializableArgument.Type<WingTypeArgument> type() {
		return type;
	}

}
