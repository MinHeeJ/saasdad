import { useEffect, useState } from 'react'; import { useParams } from 'react-router-dom'; import ReactMarkdown from 'react-markdown'; import { articleApi } from '../../api';
export default function ArticleReadPage(){const {articleCode}=useParams(); const [a,setA]=useState(null); useEffect(()=>{articleApi.get(articleCode).then(setA)},[articleCode]); if(!a)return null;
return <div><h1>{a.title}</h1><p>{a.folderTitle} / {a.publishedAt}</p><ReactMarkdown>{a.contentMd||''}</ReactMarkdown></div>}
