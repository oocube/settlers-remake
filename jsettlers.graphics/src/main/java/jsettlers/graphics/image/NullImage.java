/*******************************************************************************
 * Copyright (c) 2015, 2016
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"),
 * to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense,
 * and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER
 * DEALINGS IN THE SOFTWARE.
 *******************************************************************************/
package jsettlers.graphics.image;

import java.nio.ByteBuffer;

import go.graphics.EPrimitiveType;
import go.graphics.GLDrawContext;
import go.graphics.UnifiedDrawHandle;
import jsettlers.common.Color;
import jsettlers.graphics.image.reader.ImageMetadata;

/**
 * This is a null image.
 * <p>
 * It may be returned by image methods if the requested image is not available.
 * 
 * @author Michael Zangl
 */
public final class NullImage extends SingleImage {
	private static final int[] NULL_DATA = new int[] { 0 };
	private static final ImageMetadata NULL_IMAGE_METADATA = new ImageMetadata();
	private static final Color HOUSE_COLOR = new Color(0.65f, 0.65f, 0.65f, 1);
	private static final Color ROOF_COLOR = new Color(0.42f, 0.42f, 0.42f, 1);
	private static final Color DETAIL_COLOR = new Color(0.25f, 0.25f, 0.25f, 1);
	private static final Color WINDOW_COLOR = new Color(0.88f, 0.88f, 0.88f, 1);

	static {
		NULL_IMAGE_METADATA.width = 1;
		NULL_IMAGE_METADATA.height = 1;
		NULL_IMAGE_METADATA.offsetX = 0;
		NULL_IMAGE_METADATA.offsetY = 0;
	}

	private static NullImage instance;
	private static SingleImage landscapeinstance = null;

	/**
	 * Gets an instance of the null image.
	 * 
	 * @return An instance.
	 */
	public static NullImage getInstance() {
		if (instance == null) {
			instance = new NullImage();
		}
		return instance;
	}

	private NullImage() {
		super(ByteBuffer.allocateDirect(4).asIntBuffer(), 1, 1, 0, 0, "placeholder/null");
	}


	private static UnifiedDrawHandle houseGeometry;
	private static UnifiedDrawHandle roofGeometry;
	private static UnifiedDrawHandle doorGeometry;
	private static UnifiedDrawHandle windowGeometry;

	private static final float[] houseData = new float[] {
			-2.4f, -2.5f,
			2.4f, -2.5f,
			2.4f, 0,
			-2.4f, 0
	};
	private static final float[] roofData = new float[] {
			-3, 0,
			0, 3,
			3, 0
	};
	private static final float[] doorData = new float[] {
			-0.55f, -2.5f,
			0.55f, -2.5f,
			0.55f, -0.75f,
			-0.55f, -0.75f
	};
	private static final float[] windowData = new float[] {
			-1.7f, -0.4f,
			-0.8f, -0.4f,
			-0.8f, -1.3f,
			-1.7f, -1.3f
	};

	@Override
	public void drawOnlyImageAt(GLDrawContext gl, float x, float y, float z, Color torsoColor, float fow) {
		if (houseGeometry == null || !houseGeometry.isValid()) {
			houseGeometry = gl.createUnifiedDrawCall(4, "placeholder/house", null, null, houseData);
		}
		if (roofGeometry == null || !roofGeometry.isValid()) {
			roofGeometry = gl.createUnifiedDrawCall(3, "placeholder/house-roof", null, null, roofData);
		}
		if (doorGeometry == null || !doorGeometry.isValid()) {
			doorGeometry = gl.createUnifiedDrawCall(4, "placeholder/house-door", null, null, doorData);
		}
		if (windowGeometry == null || !windowGeometry.isValid()) {
			windowGeometry = gl.createUnifiedDrawCall(4, "placeholder/house-window", null, null, windowData);
		}

		houseGeometry.drawSimple(EPrimitiveType.Quad, x, y, z, 1, 1, HOUSE_COLOR, 1);
		roofGeometry.drawSimple(EPrimitiveType.Triangle, x, y, z, 1, 1, ROOF_COLOR, 1);
		doorGeometry.drawSimple(EPrimitiveType.Quad, x, y, z, 1, 1, DETAIL_COLOR, 1);
		windowGeometry.drawSimple(EPrimitiveType.Quad, x, y, z, 1, 1, WINDOW_COLOR, 1);
	}

	private static SingleImage guiinstance;

	/**
	 * Gets an empty landscape image.
	 * 
	 * @return The imge instance.
	 */
	public static SingleImage getForLandscape() {
		if (landscapeinstance == null) {
			landscapeinstance = new SingleImage(NULL_IMAGE_METADATA, NULL_DATA, "landscape-placeholder/null");
		}
		return landscapeinstance;
	}

	/**
	 * Gets an empty gui image.
	 * 
	 * @return The imge instance.
	 */
	public static SingleImage getForGui() {
		if (guiinstance == null) {
			guiinstance = new SingleImage(NULL_IMAGE_METADATA, NULL_DATA, "gui-placeholder/null");
		}
		return guiinstance;
	}
}
