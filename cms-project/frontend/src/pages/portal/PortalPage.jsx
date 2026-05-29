import { useEffect, useState } from 'react'; import { Link } from 'react-router-dom'; import { folderApi } from '../../api';
export default function PortalPage(){const [folders,setFolders]=useState([]); useEffect(()=>{folderApi.getRoot(true).then(setFolders)},[]);
 return <div><h2>포털</h2><ul>{folders.map(f=><li key={f.folderCode}><Link to={`/portal/folder/${f.folderCode}`}>{f.title}</Link></li>)}</ul></div>}
