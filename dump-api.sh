set -e
for j in $(find ~/.gradle .gradle -name '*.jar' 2>/dev/null); do
  unzip -Z1 "$j" 2>/dev/null | grep -x 'net/minecraft/client/Minecraft.class' >/dev/null && JAR=$j && break
done
echo "using $JAR"
mkdir -p api
unzip -Z1 "$JAR" | grep '^\(net\|com/mojang\)/.*\.class$' | sed 's/\.class$//' | sort > api/classes.txt
grep -E '/[A-Za-z]*(Sprite|TextureAtlas|DynamicTexture|TextureManager|NativeImage|MipmapGenerator|ItemModel|ItemStackRenderState|BlockStateModel|BakedQuad|QuadInstance|BlockEntityRender|EntityRenderDispatcher|ShieldSpecialRenderer|BedRenderer|EquipmentLayerRenderer|ChunkSectionLayer|SectionCompiler|FluidRenderer|FluidModel|FluidStateModelSet|RenderPipeline|RenderPipelines|RenderTypes?|LevelRenderer|ModelManager|ModelBakery|MaterialBaker)[A-Za-z]*(\$[A-Za-z]+)?$|/(Minecraft|InputConstants|KeyEvent|InputWithModifiers|Material)$|/level/block/Block$' api/classes.txt > api/wanted.txt
xargs javap -p -classpath "$JAR" < api/wanted.txt > api/api.txt
grep -E '/(SectionCompiler|SpriteLoader|TextureAtlas|CuboidItemModelWrapper|BlockEntityRenderDispatcher|EquipmentLayerRenderer|ShieldSpecialRenderer)$' api/classes.txt | xargs javap -p -c -classpath "$JAR" > api/code.txt
tar czf api.tar.gz api
