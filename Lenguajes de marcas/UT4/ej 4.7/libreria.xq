let $doc := doc("libreria.xml")
return 
<table>
  <tr>
    <th>Titulo</th> <th>Precio</th>
  </tr>
  {
    for $a in $doc//book
    return 
    <tr>
      <th>{$a/title/data()}</th>
      <th>{$a/price/data()}</th>
    </tr>
  }
</table>