import { Navigate, Route, Routes } from 'react-router-dom';
import Layout from './components/Layout';
import PortalPage from './pages/portal/PortalPage';
import FolderBrowsePage from './pages/portal/FolderBrowsePage';
import ArticleReadPage from './pages/portal/ArticleReadPage';
import AdminPage from './pages/admin/AdminPage';
import FolderViewPage from './pages/admin/FolderViewPage';
import ArticleNewPage from './pages/admin/ArticleNewPage';
import ArticleEditPage from './pages/admin/ArticleEditPage';
export default function App(){return <Routes>
  <Route path='/' element={<Navigate to='/portal' replace/>}/>
  <Route path='/portal' element={<Layout/>}><Route index element={<PortalPage/>}/><Route path='folder/:folderCode' element={<FolderBrowsePage/>}/><Route path='article/:articleCode' element={<ArticleReadPage/>}/></Route>
  <Route path='/admin' element={<Layout isAdmin/>}><Route index element={<AdminPage/>}/><Route path='folder/:folderCode' element={<FolderViewPage/>}/><Route path='article/new' element={<ArticleNewPage/>}/><Route path='article/:articleCode' element={<ArticleEditPage/>}/></Route>
</Routes>}
