"""Find the caption for each figure citation in a short, invented JATS example."""

from xml.etree import ElementTree


SAMPLE = """<article><body>
  <p>Cloud cover was lightest on the third night
     (<xref ref-type="fig" rid="f1">Figure 1</xref>).</p>
  <fig id="f1">
    <label>Figure 1</label>
    <caption><p>Cloud cover over three nights at the hilltop observatory.</p></caption>
  </fig>
</body></article>"""


def main():
    article = ElementTree.fromstring(SAMPLE)
    figures = {figure.get("id"): figure for figure in article.findall(".//fig[@id]")}
    for citation in article.findall(".//xref[@ref-type='fig']"):
        for figure_id in citation.get("rid", "").split():
            figure = figures[figure_id]
            caption = figure.find("caption")
            caption_text = " ".join("".join(caption.itertext()).split()) if caption is not None else ""
            print(f"{figure_id} | {figure.findtext('label')} | {caption_text}")


if __name__ == "__main__":
    main()
