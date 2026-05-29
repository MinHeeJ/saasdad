import { useEffect, useState } from 'react'; import { useParams, Link } from 'react-router-dom'; import { folderApi } from '../../api';
export default function FolderBrowsePage(){const {folderCode}=useParams(); const [data,setData]=useState({folders:[],articles:[]});
useEffect(()=>{folderApi.getChildren(folderCode,true).then(setData)},[folderCode]);
return <div><h2>폴더</h2><h3>하위 폴더</h3><ul>{data.folders?.map(f=><li key={f.folderCode}>{f.title}</li>)}</ul><h3>게시글</h3><ul>{data.articles?.map(a=><li key={a.articleCode}><Link to={`/portal/article/${a.articleCode}`}>{a.title}</Link></li>)}</ul></div>}
