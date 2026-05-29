import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { folderApi } from '../api';
export default function Sidebar({isAdmin}){
  const [roots,setRoots]=useState([]);
  useEffect(()=>{folderApi.getRoot(false).then(setRoots).catch(()=>{});},[]);
  if(isAdmin) return <aside className='sidebar'><h3>관리자</h3><Link to='/admin'>대시보드</Link></aside>;
  return <aside className='sidebar'><h3>폴더</h3>{roots.map(f=><Link key={f.folderCode} to={`/portal/folder/${f.folderCode}`}>{f.title}</Link>)}</aside>
}
