[xml]$xml = Get-Content "C:\dev\LTDD\A12_241A010541\docx14_extracted\word\document.xml"
$ns = New-Object System.Xml.XmlNamespaceManager($xml.NameTable)
$ns.AddNamespace("w", "http://schemas.openxmlformats.org/wordprocessingml/2006/main")
$nodes = $xml.SelectNodes("//w:t", $ns)
$out = foreach ($node in $nodes) { $node.InnerText }
$out | Out-File -Encoding utf8 "C:\dev\LTDD\A12_241A010541\lab14_text.txt"
