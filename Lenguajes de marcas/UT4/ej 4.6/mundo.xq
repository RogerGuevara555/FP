<table>
{
for $a in doc("museo.xml")/obras/obra
order by $a/autor
return if ($a/@pais="Francia") then <tr><td>{$a/titulo/text()}</td><td>{$a/autor/text()}</td></tr>
}
</table>