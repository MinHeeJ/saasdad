import { useState } from 'react'; import { articleApi } from '../../api';
export default function ArticleNewPage(){const [f,setF]=useState({title:'',folderCode:'',contentMd:''});
return <div><h2>새 게시글</h2><input placeholder='제목' value={f.title} onChange={e=>setF({...f,title:e.target.value})}/><input placeholder='folderCode' value={f.folderCode} onChange={e=>setF({...f,folderCode:e.target.value})}/><textarea value={f.contentMd} onChange={e=>setF({...f,contentMd:e.target.value})}/><button onClick={()=>articleApi.create(f)}>저장</button></div>}
