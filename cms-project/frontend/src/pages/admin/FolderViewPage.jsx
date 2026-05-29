import { useEffect, useState } from 'react'; import { useParams } from 'react-router-dom'; import { folderApi } from '../../api';
export default function FolderViewPage(){const {folderCode}=useParams(); const [data,setData]=useState({folders:[],articles:[]}); useEffect(()=>{folderApi.getChildren(folderCode,false).then(setData)},[folderCode]);
return <div><h2>폴더 관리</h2><pre>{JSON.stringify(data,null,2)}</pre></div>}
