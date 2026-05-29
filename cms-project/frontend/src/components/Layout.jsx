import { Outlet } from 'react-router-dom';
import Header from './Header';
import Sidebar from './Sidebar';
export default function Layout({isAdmin=false}){return <div><Header/><div className='main'><Sidebar isAdmin={isAdmin}/><section className='content'><Outlet/></section></div></div>}
