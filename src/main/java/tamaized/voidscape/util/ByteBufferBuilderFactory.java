package tamaized.voidscape.util;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import tamaized.beanification.Component;

@Component
public class ByteBufferBuilderFactory {

	public ByteBufferBuilder quad(VertexFormat format, int faces) {
		return ByteBufferBuilder.exactlySized(format.getVertexSize() * 4 * faces);
	}

}
