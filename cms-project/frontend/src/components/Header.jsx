import { Link, useLocation } from 'react-router-dom';
export default function Header(){const loc=useLocation(); const admin=loc.pathname.startsWith('/admin');
 return <header className='header'><div className='logo'>CMS</div><nav><Link className={!admin?'active':''} to='/portal'>포털</Link><Link className={admin?'active':''} to='/admin'>관리자</Link></nav><div><input placeholder='검색어를 입력하세요...'/></div></header>}
