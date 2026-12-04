"""Valida el ejemplo sin acceder a Internet. Requiere Python y lxml."""
from pathlib import Path
from lxml import etree

base = Path(__file__).resolve().parent
parser = etree.XMLParser(no_network=True, resolve_entities=False)
schema = etree.XMLSchema(etree.parse(str(base / 'xsd/EuropassSchema_V3.0.xsd'), parser))
document = etree.parse(str(base / 'curriculum_europass_v3.xml'), parser)
schema.assertValid(document)
print('VALIDO: curriculum_europass_v3.xml cumple Europass XML V3.0 final. Errores: 0.')
