package codes.abdullah.gdx.screens;

import static codes.abdullah.gdx.Utils.ppm;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;

import codes.abdullah.gdx.UIView;

public class PlayMap implements UIView {
	private final Rectangle mapRect;

	private TmxMapLoader mapLoader;
	private TiledMap tiledMap;
	private OrthogonalTiledMapRenderer tiledRenderer;
	private PlayScreen ps;

	public PlayMap(PlayScreen ps) {
		this.ps = ps;
		this.mapLoader = new TmxMapLoader();
		this.tiledMap = mapLoader.load("mario/map/tmx/1-1.tmx");
		this.tiledRenderer = new OrthogonalTiledMapRenderer(tiledMap, ppm(1));
		int mapWidth = tiledMap.getProperties().get("width", Integer.class)
				* tiledMap.getProperties().get("tilewidth", Integer.class);
		int mapHeight = tiledMap.getProperties().get("height", Integer.class)
				* tiledMap.getProperties().get("tileheight", Integer.class);
		this.mapRect = new Rectangle(0, 0, ppm(mapWidth), ppm(mapHeight));
	}
	
	public TiledMap getTiledMap() {
		return tiledMap;
	}
	
	public OrthogonalTiledMapRenderer getTiledRenderer() {
		return tiledRenderer;
	}

	@Override
	public void dispose() {
		tiledRenderer.dispose();
	}

	public void centerCameraY() {
		// =====================
		// to center the cam to map Y axis, the map Y-center is mapHeight /2, and the
		// Y-center of upper part is (mapHeight + (mapHeight /2)) / 2
		// =====================

		// =====================
		// why no ppm for the viewport.getWorldWidth()/2? because already did when
		// initial the viewport instance
		// =====================
		Vector3 v = new Vector3(ps.getViewport().getWorldWidth() / 2, (mapRect.height + (mapRect.height / 2)) / 2, 0);
		ps.getCamera().position.set(v);

	}

	@Override
	public void render(float delta) {
		tiledRenderer.setView(ps.getCamera());
		tiledRenderer.render();
	}
}
