for $a in doc("libreria.xml")//book
let $cat := $a/@category/data()
let $title := $a/title/data()
return concat($cat, ": ", $title)